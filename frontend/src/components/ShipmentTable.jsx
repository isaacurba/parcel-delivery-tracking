import StatusBadge from "./StatusBadge";

function ShipmentTable({ shipments, onUpdateStatus }) {
    return (
        <div className="overflow-hidden rounded-2xl border border-slate-200 bg-white shadow-sm">
            <div className="border-b border-slate-100 px-6 py-5">
                <h2 className="text-lg font-bold text-[#172638]">
                    All Shipments
                </h2>
                <p className="mt-1 text-sm text-slate-500">
                    Manage and monitor your parcel deliveries.
                </p>
            </div>

            <div className="overflow-x-auto">
                <table className="w-full text-left text-sm">
                    <thead className="bg-[#172638] text-xs uppercase tracking-wider text-white">
                    <tr>
                        <th className="px-6 py-4 font-semibold">Tracking Number</th>
                        <th className="px-6 py-4 font-semibold">Sender</th>
                        <th className="px-6 py-4 font-semibold">Recipient</th>
                        <th className="px-6 py-4 font-semibold">Destination</th>
                        <th className="px-6 py-4 font-semibold">Status</th>
                        <th className="px-6 py-4 font-semibold">Date</th>
                        <th className="px-6 py-4 text-center font-semibold">Action</th>
                    </tr>
                    </thead>

                    <tbody className="divide-y divide-slate-100">
                    {shipments.length === 0 ? (
                        <tr>
                            <td
                                colSpan="7"
                                className="px-6 py-12 text-center text-slate-500"
                            >
                                No shipments found.
                            </td>
                        </tr>
                    ) : (
                        shipments.map((shipment) => (
                            <tr
                                key={shipment.id}
                                className="transition hover:bg-orange-50/40"
                            >
                                <td className="whitespace-nowrap px-6 py-4 font-bold text-orange-600">
                                    {shipment.trackingNumber}
                                </td>

                                <td className="whitespace-nowrap px-6 py-4 text-slate-700">
                                    {shipment.sender}
                                </td>

                                <td className="whitespace-nowrap px-6 py-4 text-slate-700">
                                    {shipment.recipient}
                                </td>

                                <td className="whitespace-nowrap px-6 py-4 text-slate-700">
                                    {shipment.destinationCity}
                                </td>

                                <td className="whitespace-nowrap px-6 py-4">
                                    <StatusBadge status={shipment.currentStatus} />
                                </td>

                                <td className="whitespace-nowrap px-6 py-4 text-slate-500">
                                    {new Date(shipment.createdAt).toLocaleDateString()}
                                </td>

                                <td className="whitespace-nowrap px-6 py-4 text-center">
                                    <button
                                        onClick={() => onUpdateStatus(shipment)}
                                        disabled={shipment.currentStatus === "DELIVERED"}
                                        className="rounded-lg bg-[#172638] px-4 py-2 text-xs font-semibold text-white transition hover:bg-orange-600 disabled:cursor-not-allowed disabled:bg-slate-300"
                                    >
                                        Update Status
                                    </button>
                                </td>
                            </tr>
                        ))
                    )}
                    </tbody>
                </table>
            </div>
        </div>
    );
}

export default ShipmentTable;