import {createBrowserRouter} from "react-router";
import Shipments from "../pages/Shipment";
import CreateShipment from "../pages/CreateShipment";
import TrackShipment from "../pages/TrackShipment";

export const router = createBrowserRouter([
    {
        path : "/",
        element: <Shipments/>
    },
    {
        path: "/create-shipment",
        element: <CreateShipment/>
    },
    {
        path: "/track",
        element: <TrackShipment />,
    }
])

