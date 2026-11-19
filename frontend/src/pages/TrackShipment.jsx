import { useState } from "react";
import { Link } from "react-router";
import { trackShipment } from "../services/shipmentService";
import StatusBadge from "../components/StatusBadge";

function TrackShipment() {
    const [trackingNumber, setTrackingNumber] = useState("");
    const [shipment, setShipment] = useState(null);
    const [loading, setLoading] = useState(false);
    const [error, setError] = useState("");

    const handleTrack = async (e) => {
        e.preventDefault();

        setLoading(true);
        setError("");
        setShipment(null);

        try {
            const data = await trackShipment(trackingNumber.trim().toUpperCase());
            setShipment(data);
        } catch (err) {
            console.error(err);
            setError(
                err.response?.data?.message ||
                "Shipment not found. Please check your tracking number."
            );
        } finally {
            setLoading(false);
        }
    };

    return (
        <div className="min-h-screen bg-[#f5f4f1] px-5 py-12">
            <div className="mx-auto max-w-4xl">

                <div className="mb-10 flex items-center justify-between">
                    <h2 className="text-xl font-bold text-[#172638]">
                        ParcelTrack
                    </h2>
                    <Link
                        to="/"
                        className="text-sm font-semibold text-orange-600 hover:text-orange-700"
                    >
                        Staff Dashboard →
                    </Link>
                </div>

                <div className="mb-10 text-center">
                    <p className="mb-3 text-xs font-bold uppercase tracking-[0.2em] text-orange-600">
                        Parcel Delivery Tracking
                    </p>
                    <h1 className="text-4xl font-bold text-[#172638]">
                        Track Your Shipment
                    </h1>
                    <p className="mt-3 text-slate-500">
                        Enter your tracking number to follow your parcel.
                    </p>
                </div>

                <form
                    onSubmit={handleTrack}
                    className="mb-10 rounded-2xl border border-slate-200 bg-white p-6 shadow-sm"
                >
                    <label className="mb-2 block text-sm font-semibold text-slate-700">
                        Tracking Number
                    </label>

                    <div className="flex flex-col gap-3 sm:flex-row">
                        <input
                            type="text"
                            value={trackingNumber}
                            onChange={(e) => setTrackingNumber(e.target.value)}
                            placeholder="e.g. PCL-XXXXXXXXXXXX"
                            required
                            className="flex-1 rounded-xl border border-slate-200 px-4 py-3 outline-none focus:border-orange-500 focus:ring-2 focus:ring-orange-100"
                        />

                        <button
                            type="submit"
                            disabled={loading}
                            className="rounded-xl bg-orange-600 px-8 py-3 font-semibold text-white transition hover:bg-orange-700 disabled:opacity-50"
                        >
                            {loading ? "Tracking..." : "Track Shipment"}
                        </button>
                    </div>

                    {error && (
                        <p className="mt-3 text-sm font-medium text-red-600">
                            {error}
                        </p>
                    )}
                </form>

                {shipment && (
                    <div className="space-y-6">

                        <div className="rounded-2xl border border-slate-200 bg-white p-6 shadow-sm">
                            <div className="flex flex-col justify-between gap-4 sm:flex-row">
                                <div>
                                    <p className="text-xs font-semibold uppercase text-slate-400">
                                        Tracking Number
                                    </p>
                                    <h2 className="mt-2 text-xl font-bold text-orange-600">
                                        {shipment.trackingNumber}
                                    </h2>
                                </div>

                                <StatusBadge status={shipment.currentStatus} />
                            </div>

                            <div className="mt-6 grid gap-5 border-t border-slate-100 pt-6 sm:grid-cols-3">
                                <div>
                                    <p className="text-xs text-slate-400">Sender</p>
                                    <p className="mt-1 font-semibold text-[#172638]">
                                        {shipment.sender}
                                    </p>
                                </div>

                                <div>
                                    <p className="text-xs text-slate-400">Recipient</p>
                                    <p className="mt-1 font-semibold text-[#172638]">
                                        {shipment.recipient}
                                    </p>
                                </div>

                                <div>
                                    <p className="text-xs text-slate-400">Destination</p>
                                    <p className="mt-1 font-semibold text-[#172638]">
                                        {shipment.destinationCity}
                                    </p>
                                </div>
                            </div>
                        </div>

                        <div className="rounded-2xl border border-slate-200 bg-white p-6 shadow-sm">
                            <h2 className="mb-7 text-lg font-bold text-[#172638]">
                                Shipment History
                            </h2>

                            {shipment.trackingEvents?.length ? (
                                <div className="space-y-6">
                                    {[...shipment.trackingEvents]
                                        .sort(
                                            (a, b) =>
                                                new Date(b.eventTime) - new Date(a.eventTime)
                                        )
                                        .map((event) => (
                                            <div key={event.id} className="flex gap-4">
                                                <div className="flex flex-col items-center">
                                                    <div className="h-3 w-3 rounded-full bg-orange-500 ring-4 ring-orange-100" />
                                                    <div className="mt-2 h-full w-0.5 bg-slate-200" />
                                                </div>

                                                <div className="pb-2">
                                                    <p className="font-bold text-[#172638]">
                                                        {event.status.replaceAll("_", " ")}
                                                    </p>
                                                    <p className="mt-1 text-sm text-slate-500">
                                                        {event.location}
                                                    </p>

                                                    {event.note && (
                                                        <p className="mt-1 text-sm text-slate-600">
                                                            {event.note}
                                                        </p>
                                                    )}

                                                    <p className="mt-2 text-xs text-slate-400">
                                                        {new Date(event.eventTime).toLocaleString()}
                                                    </p>
                                                </div>
                                            </div>
                                        ))}
                                </div>
                            ) : (
                                <p className="text-sm text-slate-500">
                                    No tracking events available.
                                </p>
                            )}
                        </div>
                    </div>
                )}
            </div>
        </div>
    );
}

export default TrackShipment;