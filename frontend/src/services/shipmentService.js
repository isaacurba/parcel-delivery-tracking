import api from "/api.js";

export const createShipment = async (payload) =>{
    const response = await api.post("/shipments", payload);
    return response.data;
}

export const getShipment = async (status) =>{
    const response = await api.get("/shipments",{
        params: status ? {status} : {}
    })
    return response.data;
}

export const addTrackingEvent = async (shipmentId, payload) => {
    const response = await api.post(`/shipments/${shipmentId}/events`, payload);
    return response.data;
}

export const trackShipment = async (trackingNumber)=>{
    const response = await api.get(`/shipments/${trackingNumber}`);
    return response.data;
}
