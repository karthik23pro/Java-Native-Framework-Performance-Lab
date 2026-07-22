package com.performance.lab.employee;

import io.micronaut.http.HttpResponse;
import io.micronaut.http.annotation.*;

import java.net.URI;
import java.util.List;

@Controller("/employees")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @Get
    public List<Employee> getAll() {
        return service.findAll();
    }

    @Get("/{id}")
    public HttpResponse<Employee> getById(Long id) {
        return service.findById(id)
                .map(HttpResponse::ok)
                .orElse(HttpResponse.notFound());
    }

    @Post
    public HttpResponse<Employee> create(@Body Employee employee) {
        Employee saved = service.create(employee);
        return HttpResponse.created(saved)
                .headers(headers -> headers.location(URI.create("/employees/" + saved.getId())));
    }

    @Put("/{id}")
    public HttpResponse<Employee> update(Long id, @Body Employee employee) {
        return HttpResponse.ok(service.update(id, employee));
    }

    @Delete("/{id}")
    public HttpResponse<?> delete(Long id) {
        service.delete(id);
        return HttpResponse.noContent();
    }
}