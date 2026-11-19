import { useState } from "react";
import { createShipment } from "../services/shipmentService";
import { useNavigate } from "react-router";

function CreateShipment() {
    const [formData, setFormData] = useState({
        sender: "",
        recipient: "",
        recipientPhone: "",
        destinationCity: "",
    });

    const [loading, setLoading] = useState(false);
    const [error, setError] = useState("");
    const [success, setSuccess] = useState(null);

    const navigate = useNavigate();

    const handleChange = (e) => {
        const { name, value } = e.target;

        setFormData((previousData) => ({
            ...previousData,
            [name]: value,
        }));
    };

    const handleSubmit = async (e) => {
        e.preventDefault();

        setLoading(true);
        setError("");
        setSuccess(null);

        try {
            const data = await createShipment(formData);
            setSuccess(data);

            setFormData({
                sender: "",
                recipient: "",
                recipientPhone: "",
                destinationCity: "",
            });
        } catch (error) {
            console.error(error);
            setError("Unable to create shipment. Please try again.");
        } finally {
            setLoading(false);
        }
    };

    const inputClass =
        "w-full rounded-lg border border-slate-200 bg-slate-50 px-4 py-3 text-sm text-slate-800 outline-none transition placeholder:text-slate-400 focus:border-orange-400 focus:bg-white focus:ring-4 focus:ring-orange-100";

    return (
        <div className="min-h-screen bg-[#f5f4f1] p-6 lg:p-10">
            <div className="mx-auto max-w-5xl">

                {/* Heading */}
                <div className="mb-9">

                    <button
                        type="button"
                        onClick={() => navigate(-1)}
                        className="mb-6 inline-flex items-center gap-2 text-sm font-semibold text-slate-500 transition hover:text-orange-600"
                    >
                        <span className="text-lg">←</span>
                        Back
                    </button>

                    <div className="mb-3 flex items-center gap-2 text-xs font-bold uppercase tracking-[0.2em] text-orange-600">
                        <span className="h-2 w-2 rounded-full bg-orange-500"></span>
                        Shipment Management
                    </div>

                    <h1 className="text-3xl font-bold tracking-tight text-slate-900">
                        Create a shipment
                    </h1>

                    <p className="mt-2 text-sm text-slate-500">
                        Enter the parcel details below to register a new delivery.
                    </p>
                </div>

                <div className="grid gap-6 lg:grid-cols-[1fr_280px]">

                    {/* Form */}
                    <form
                        onSubmit={handleSubmit}
                        className="overflow-hidden rounded-2xl border border-slate-200 bg-white shadow-sm"
                    >
                        <div className="border-b border-slate-100 px-6 py-6 sm:px-8">
                            <h2 className="text-lg font-bold text-slate-900">
                                Delivery information
                            </h2>
                            <p className="mt-1 text-sm text-slate-500">
                                Provide accurate sender and recipient details.
                            </p>
                        </div>

                        <div className="space-y-6 px-6 py-7 sm:px-8">

                            <div>
                                <h3 className="mb-4 text-xs font-bold uppercase tracking-wider text-slate-400">
                                    Sender details
                                </h3>

                                <label
                                    htmlFor="sender"
                                    className="mb-2 block text-sm font-semibold text-slate-700"
                                >
                                    Sender's full name
                                </label>

                                <input
                                    id="sender"
                                    name="sender"
                                    type="text"
                                    value={formData.sender}
                                    onChange={handleChange}
                                    placeholder="Enter sender's name"
                                    required
                                    className={inputClass}
                                />
                            </div>

                            <div className="border-t border-slate-100 pt-6">
                                <h3 className="mb-4 text-xs font-bold uppercase tracking-wider text-slate-400">
                                    Recipient details
                                </h3>

                                <div className="grid gap-5 sm:grid-cols-2">
                                    <div>
                                        <label
                                            htmlFor="recipient"
                                            className="mb-2 block text-sm font-semibold text-slate-700"
                                        >
                                            Recipient's full name
                                        </label>

                                        <input
                                            id="recipient"
                                            name="recipient"
                                            type="text"
                                            value={formData.recipient}
                                            onChange={handleChange}
                                            placeholder="Enter recipient's name"
                                            required
                                            className={inputClass}
                                        />
                                    </div>

                                    <div>
                                        <label
                                            htmlFor="recipientPhone"
                                            className="mb-2 block text-sm font-semibold text-slate-700"
                                        >
                                            Phone number
                                        </label>

                                        <input
                                            id="recipientPhone"
                                            name="recipientPhone"
                                            type="tel"
                                            value={formData.recipientPhone}
                                            onChange={handleChange}
                                            placeholder="Enter phone number"
                                            required
                                            className={inputClass}
                                        />
                                    </div>
                                </div>
                            </div>

                            <div className="border-t border-slate-100 pt-6">
                                <h3 className="mb-4 text-xs font-bold uppercase tracking-wider text-slate-400">
                                    Delivery destination
                                </h3>

                                <label
                                    htmlFor="destinationCity"
                                    className="mb-2 block text-sm font-semibold text-slate-700"
                                >
                                    Destination city
                                </label>

                                <input
                                    id="destinationCity"
                                    name="destinationCity"
                                    type="text"
                                    value={formData.destinationCity}
                                    onChange={handleChange}
                                    placeholder="e.g. Lagos, Abuja, Ibadan"
                                    required
                                    className={inputClass}
                                />
                            </div>

                            {error && (
                                <div className="rounded-lg border border-red-100 bg-red-50 p-4 text-sm text-red-700">
                                    {error}
                                </div>
                            )}

                            {success && (
                                <div className="rounded-lg border border-green-200 bg-green-50 p-4">
                                    <p className="font-semibold text-green-800">
                                        Shipment created successfully!
                                    </p>
                                    <p className="mt-2 text-sm text-green-700">
                                        Tracking number:{" "}
                                        <span className="font-bold">
                                            {success.trackingNumber}
                                        </span>
                                    </p>
                                </div>
                            )}

                            <div className="flex justify-end border-t border-slate-100 pt-6">
                                <button
                                    type="submit"
                                    disabled={loading}
                                    className="rounded-lg bg-orange-500 px-7 py-3 text-sm font-bold text-white shadow-sm transition hover:bg-orange-600 active:scale-[0.98] disabled:cursor-not-allowed disabled:opacity-60"
                                >
                                    {loading ? "Registering shipment..." : "Register Shipment →"}
                                </button>
                            </div>
                        </div>
                    </form>

                    {/* Side information */}
                    <aside className="space-y-5">
                        <div className="rounded-2xl bg-[#172638] p-6 text-white shadow-sm">
                            <div className="mb-5 flex h-12 w-12 items-center justify-center rounded-xl bg-orange-500 text-2xl">
                                📦
                            </div>

                            <h3 className="text-lg font-bold">
                                Every delivery starts here.
                            </h3>

                            <p className="mt-3 text-sm leading-6 text-slate-300">
                                Register a parcel to generate its unique tracking
                                number and begin monitoring its delivery journey.
                            </p>

                            <div className="mt-6 border-t border-slate-600 pt-5">
                                <p className="text-xs font-semibold uppercase tracking-wider text-slate-400">
                                    Initial shipment status
                                </p>
                                <span className="mt-3 inline-flex rounded-full bg-orange-500/15 px-3 py-1.5 text-xs font-bold text-orange-400">
                                    CREATED
                                </span>
                            </div>
                        </div>

                        <div className="rounded-2xl border border-slate-200 bg-white p-6">
                            <h3 className="font-bold text-slate-900">
                                Before you continue
                            </h3>

                            <ul className="mt-4 space-y-3 text-sm text-slate-600">
                                <li className="flex gap-2">
                                    <span className="text-orange-500">✓</span>
                                    Verify the sender's name.
                                </li>
                                <li className="flex gap-2">
                                    <span className="text-orange-500">✓</span>
                                    Confirm the recipient's phone number.
                                </li>
                                <li className="flex gap-2">
                                    <span className="text-orange-500">✓</span>
                                    Enter the correct destination city.
                                </li>
                            </ul>
                        </div>
                    </aside>
                </div>
            </div>
        </div>
    );
}

export default CreateShipment;