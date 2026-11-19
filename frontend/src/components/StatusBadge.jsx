function StatusBadge({ status }) {
    const statusStyles = {
        CREATED: "bg-gray-100 text-gray-700",
        PICKED_UP: "bg-blue-100 text-blue-700",
        IN_TRANSIT: "bg-indigo-100 text-indigo-700",
        OUT_FOR_DELIVERY: "bg-orange-100 text-orange-700",
        DELIVERED: "bg-green-100 text-green-700",
        FAILED: "bg-red-100 text-red-700",
    };

    return (
        <span
            className={`inline-flex rounded-full px-3 py-1 text-xs font-semibold ${
                statusStyles[status] || "bg-gray-100 text-gray-700"
            }`}
        >
      {status.replaceAll("_", " ")}
    </span>
    );
}

export default StatusBadge;