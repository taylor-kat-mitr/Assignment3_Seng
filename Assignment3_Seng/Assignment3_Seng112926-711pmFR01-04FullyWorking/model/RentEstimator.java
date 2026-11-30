//FR-07

package model;

public class RentEstimator {

    private static CityZone getCityZone(Property property) {

        if (property instanceof House house) {
            return house.getZoneID();
        }

        if (property instanceof Apartment apartment) {
            return apartment.getCityZone();
        }

        return null;
    }

    private static int getArea(Property property) {

        if (property instanceof House house) {
            return house.getSquareMetersArea();
        }

        if (property instanceof Apartment apartment) {
            return apartment.getSquareMetersArea();
        }

        return 0;
    }

    // FR-07: Estimates rent using property area and city zone rate.
    public static double estimateRentAndManagementCosts(
            Property property) {

        if (property == null) {
            throw new IllegalArgumentException(
                "Property cannot be null."
            );
        }

        CityZone zone = getCityZone(property);

        if (zone == null) {
            throw new IllegalArgumentException(
                "Property has no city zone."
            );
        }

        int area = getArea(property);

        if (area <= 0) {
            throw new IllegalArgumentException(
                "Property area must be greater than zero."
            );
        }

        double estimatedRent =
            area * zone.getRentRatePerSquareMeter();

        return estimatedRent;
    }
}
