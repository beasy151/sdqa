package builder.common;

import helpers.directory.transfer.Country;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Builder
@Accessors(fluent = true,chain = true)
@AllArgsConstructor
public class LocationVO {
    @Builder.Default
    private String townName = "Населенный пункт";
    @Builder.Default
    private String districtName = "Название района";
    @Builder.Default
    private Country country = Country.AD;
    @Builder.Default
    private String streetName = "Советская";
    @Builder.Default
    private String buildingNumber = "1";
    @Builder.Default
    private String department = "1";
    @Builder.Default
    private Integer postCode = 234899;
    @Builder.Default
    private String countrySubDivision = "Минская";
    @Builder.Default
    private String addressLine = "Советская д.1 кв.1";
    @Builder.Default
    private Double latitude = 2.54355;
    @Builder.Default
    private Double longitude = 45.23424;
    @Builder.Default
    private String addInfo = "Дополнительная информация о местоположении";
}
