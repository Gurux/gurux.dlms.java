package gurux.dlms.objects;

/**
 * G3-PLC 6LoWPAN routing table.
 */
public class GXDLMSRoutingTable {
    /**
     * Creates a {@code GXDLMSRoutingTable} with default values.
     */
    public GXDLMSRoutingTable() {
    }

    /**
     * Address of the destination.
     */
    private int destinationAddress;

    /**
     * Address of the next hop on the route towards the destination.
     */
    private int nextHopAddress;

    /**
     * Cumulative link cost along the route towards the destination.
     */
    private int routeCost;

    /**
     * Number of hops of the selected route to the destination.
     */
    private short hopCount;

    /**
     * Number of weak links to destination.
     */
    private short weakLinkCount;

    /**
     * Remaining time in minutes until when this entry in the routing table is
     * considered valid.
     */
    private int validTime;

    /**
     * Returns the destination address.
     * @return Address of the destination.
     */
    public final int getDestinationAddress() {
        return destinationAddress;
    }

    /**
     * Sets the destination address.
     * @param value
     *            Address of the destination.
     */
    public final void setDestinationAddress(final int value) {
        destinationAddress = value;
    }

    /**
     * Returns the next hop address.
     * @return Address of the next hop on the route towards the destination.
     */
    public final int getNextHopAddress() {
        return nextHopAddress;
    }

    /**
     * Sets the next hop address.
     * @param value
     *            Address of the next hop on the route towards the destination.
     */
    public final void setNextHopAddress(final int value) {
        nextHopAddress = value;
    }

    /**
     * Returns the route cost.
     * @return Cumulative link cost along the route towards the destination.
     */
    public final int getRouteCost() {
        return routeCost;
    }

    /**
     * Sets the route cost.
     * @param value
     *            Cumulative link cost along the route towards the destination.
     */
    public final void setRouteCost(final int value) {
        routeCost = value;
    }

    /**
     * Returns the hop count.
     * @return Number of hops of the selected route to the destination.
     */
    public final short getHopCount() {
        return hopCount;
    }

    /**
     * Sets the hop count.
     * @param value
     *            Number of hops of the selected route to the destination.
     */
    public final void setHopCount(final short value) {
        hopCount = value;
    }

    /**
     * Returns the weak link count.
     * @return Number of weak links to destination.
     */
    public final short getWeakLinkCount() {
        return weakLinkCount;
    }

    /**
     * Sets the weak link count.
     * @param value
     *            Number of weak links to destination.
     */
    public final void setWeakLinkCount(final short value) {
        weakLinkCount = value;
    }

    /**
     * Returns the valid time.
     * @return Remaining time in minutes until when this entry in the routing
     *         table is considered valid.
     */
    public final int getValidTime() {
        return validTime;
    }

    /**
     * Sets the valid time.
     * @param value
     *            Remaining time in minutes until when this entry in the routing
     *            table is considered valid.
     */
    public final void setValidTime(final int value) {
        validTime = value;
    }
}