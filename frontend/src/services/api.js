import axios from "axios";

const API = import.meta.env.VITE_API_URL;
const api = axios.create({
    baseURL: API || "http://localhost:8080/api",
    headers:{
        "Content-Type": "application/json",
    },
});


export default api;