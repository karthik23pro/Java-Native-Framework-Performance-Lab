package com.performance.lab.resource;

import com.performance.lab.entity.Employee;
import com.performance.lab.repository.EmployeeRepository;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Path("/employees")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class EmployeeResource {

    @Inject
    EmployeeRepository repository;

    @GET
    public List<Employee> getAll() {
        return repository.listAll();
    }

    @GET
    @Path("/{id}")
    public Response getById(@PathParam("id") Long id) {
        Employee employee = repository.findById(id);

        if (employee == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }

        return Response.ok(employee).build();
    }

    @POST
    @Transactional
    public Response create(Employee employee) {
        repository.persist(employee);
        return Response.status(Response.Status.CREATED).entity(employee).build();
    }

    @PUT
    @Path("/{id}")
    @Transactional
    public Response update(@PathParam("id") Long id, Employee updatedEmployee) {

        Employee employee = repository.findById(id);

        if (employee == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }

        employee.name = updatedEmployee.name;
        employee.email = updatedEmployee.email;
        employee.department = updatedEmployee.department;
        employee.salary = updatedEmployee.salary;

        return Response.ok(employee).build();
    }

    @DELETE
    @Path("/{id}")
    @Transactional
    public Response delete(@PathParam("id") Long id) {

        Employee employee = repository.findById(id);

        if (employee == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }

        repository.delete(employee);

        return Response.noContent().build();
    }
}