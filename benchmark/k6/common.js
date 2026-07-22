import http from 'k6/http';
import { check } from 'k6';

export function createEmployee(baseUrl) {

    const payload = JSON.stringify({
        name: "John Doe",
        email: `john-${__VU}-${__ITER}-${Math.random().toString(36).substring(2, 10)}@example.com`,
        department: "IT",
        salary: 50000
    });

    const params = {
        headers: {
            "Content-Type": "application/json"
        }
    };

    const res = http.post(`${baseUrl}/employees`, payload, params);

   check(res, {
       "status is 201": (r) => {
           if (r.status !== 201) {
               console.log(`Status: ${r.status}, Body: ${r.body}`);
           }
           return r.status === 201;
       }
   });
}