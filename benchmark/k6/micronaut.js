import { createEmployee } from "./common.js";

export const options = {
    vus: 50,
    duration: "30s",
};

export default function () {
    createEmployee("http://localhost:8080");
}