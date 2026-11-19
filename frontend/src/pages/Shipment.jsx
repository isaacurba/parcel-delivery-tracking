import { useEffect, useState } from "react";
import StatCard from "../components/StatCard";
import ShipmentTable from "../components/ShipmentTable";
import { getShipments } from "../services/shipmentService.js";
import { Link } from "react-router";
import UpdateStatusModal from "../components/UpdateStatusModal";
import { addTrackingEvent } from "../services/shipmentService.js";

function Shipments() {
    const [shipments, setShipments] = useState([]);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState("");
    const [selectedStatus, setSelectedStatus] = useState("");
    const [selectedShipment, setSelectedShipment] = useState(null);
    const [updating, setUpdating] = useState(false);

    const handleUpdateStatus = (shipment) => {
        setSelectedShipment(shipment);
    };

    const handleSubmitStatus = async (eventData) => {
        setUpdating(true);

        try {
            await addTrackingEvent(selectedShipment.id, eventData);
            setSelectedShipment(null);
            const data = await getShipments(selectedStatus || undefined);
            setShipments(data);
        } catch (error) {
            console.error(error);
            alert(error.response?.data?.message || "Failed to update shipment status.");
        } finally {
            setUpdating(false);
        }
    };

    useEffect(() => {
        const fetchShipments = async () => {
            setLoading(true);
            setError("");

            try {
                const data = await getShipments(selectedStatus || undefined);
                setShipments(data);
            } catch (error) {
                console.error(error);
                setError("Failed to load shipments. Please try again.");
            } finally {
                setLoading(false);
            }
        };

        fetchShipments();
    }, [selectedStatus]);

    if (loading) {
        return (
            <div className="flex min-h-screen items-center justify-center bg-[#f5f4f1]">
                <div className="text-center">
                    <div className="mx-auto mb-3 h-8 w-8 animate-spin rounded-full border-4 border-slate-200 border-t-orange-500"></div>
                    <p className="text-sm font-medium text-slate-500">
                        Loading your shipments...
                    </p>
                </div>
            </div>
        );
    }

    if (error) {
        return (
            <div className="flex min-h-screen items-center justify-center bg-[#f5f4f1] p-6">
                <div className="rounded-xl border border-red-100 bg-white p-8 text-center shadow-sm">
                    <p className="font-semibold text-red-600">{error}</p>
                    <button
                        onClick={() => setSelectedStatus("")}
                        className="mt-4 text-sm font-semibold text-orange-600 hover:text-orange-700"
                    >
                        Clear filter and try again
                    </button>
                </div>
            </div>
        );
    }

    return (
        <div className="min-h-screen bg-[#f5f4f1] p-6 lg:p-10">

            {/* Page heading */}
            <div className="mb-9 flex flex-col justify-between gap-5 sm:flex-row sm:items-center">
                <div>
                    <div className="mb-3 flex items-center gap-2 text-xs font-bold uppercase tracking-[0.2em] text-orange-600">
                        <span className="h-2 w-2 rounded-full bg-orange-500"></span>
                        Logistics Overview
                    </div>

                    <h1 className="text-3xl font-bold tracking-tight text-slate-900">
                        Shipments
                    </h1>

                    <p className="mt-2 text-sm text-slate-500">
                        Keep track of every parcel and its delivery journey.
                    </p>
                </div>

                <Link
                    to="/create-shipment"
                    className="inline-flex items-center justify-center gap-2 rounded-lg bg-orange-500 px-6 py-3 text-sm font-bold text-white shadow-sm transition hover:bg-orange-600 active:scale-[0.98]"
                >
                    <span className="text-lg">+</span>
                    Create Shipment
                </Link>
            </div>

            {/* Statistics */}
            <div className="mb-9 grid grid-cols-1 gap-5 sm:grid-cols-2 xl:grid-cols-4">
                <StatCard
                    title="Total Shipments"
                    value={shipments.length}
                    icon="📦"
                    description="Registered shipments"
                />

                <StatCard
                    title="Pending"
                    value={shipments.filter(s => s.currentStatus === "CREATED").length}
                    icon="⏳"
                    description="Awaiting pickup"
                />

                <StatCard
                    title="In Transit"
                    value={shipments.filter(s => s.currentStatus === "IN_TRANSIT").length}
                    icon="🚚"
                    description="Currently on the move"
                />

                <StatCard
                    title="Delivered"
                    value={shipments.filter(s => s.currentStatus === "DELIVERED").length}
                    icon="✓"
                    description="Successfully delivered"
                />
            </div>

            {/* Shipment list section */}
            <div className="overflow-hidden rounded-2xl border border-slate-200 bg-white shadow-sm">

                <div className="flex flex-col justify-between gap-4 border-b border-slate-100 px-6 py-6 sm:flex-row sm:items-center sm:px-8">
                    <div>
                        <h2 className="text-lg font-bold text-slate-900">
                            All Shipments
                        </h2>
                        <p className="mt-1 text-sm text-slate-500">
                            View and manage your registered deliveries.
                        </p>
                    </div>

                    <div className="flex items-center gap-3">
                        <span className="text-xs font-semibold uppercase tracking-wider text-slate-400">
                            Filter by status
                        </span>

                        <select
                            value={selectedStatus}
                            onChange={(e) => setSelectedStatus(e.target.value)}
                            className="rounded-lg border border-slate-200 bg-slate-50 px-4 py-2.5 text-sm font-medium text-slate-700 outline-none transition focus:border-orange-400 focus:bg-white focus:ring-4 focus:ring-orange-100"
                        >
                            <option value="">All Statuses</option>
                            <option value="CREATED">Created</option>
                            <option value="PICKED_UP">Picked Up</option>
                            <option value="IN_TRANSIT">In Transit</option>
                            <option value="OUT_FOR_DELIVERY">Out for Delivery</option>
                            <option value="DELIVERED">Delivered</option>
                            <option value="FAILED">Failed</option>
                        </select>
                    </div>
                </div>

                <ShipmentTable
                    shipments={shipments}
                    onUpdateStatus={handleUpdateStatus}
                />

                <div className="border-t border-slate-100 px-6 py-4">
                    <p className="text-xs text-slate-400">
                        Showing <span className="font-bold text-slate-700">{shipments.length}</span> shipment(s)
                    </p>
                </div>
            </div>

            <UpdateStatusModal
                shipment={selectedShipment}
                onClose={() => setSelectedShipment(null)}
                onSubmit={handleSubmitStatus}
                loading={updating}
            />
        </div>
    );
}

export default Shipments;