package builder;

import builder.common.ContactDetailsVO;
import builder.common.LocationVO;
import builder.common.ScheduleVO;
import helpers.directory.atm.AtmAccessibility;
import helpers.directory.common.Segments;
import helpers.directory.common.Status;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

@Data
@Builder
@Accessors(fluent = true,chain = true)
@AllArgsConstructor
public class DepartmentVO {
    @Builder.Default
    private ServiceDepartmentVO service = ServiceDepartmentVO.builder().build();
    @Builder.Default
    private LocationVO location = LocationVO.builder().build();
    @Builder.Default
    private List<AtmAccessibility> accessibility = List.of(AtmAccessibility.BRAILLE,AtmAccessibility.AUTO_DOORS);
    @Builder.Default
    private DepartmentInfoVO info = DepartmentInfoVO.builder().build();

    @Data
    @Builder
    @AllArgsConstructor
    public static class ServiceDepartmentVO {
        @Builder.Default
        private String name = "Подразделение созданное автотестом";
        @Builder.Default
        private String id = "23";
        @Builder.Default
        private Boolean wifi = true;
        @Builder.Default
        private Boolean eQueue = true;
        @Builder.Default
        private Status status = Status.ACTIVE;
        @Builder.Default
        private List<AtmAccessibility> helpers = List.of(AtmAccessibility.EXT_RAMP);
    }

    @Data
    @Builder
    @AllArgsConstructor
    public static class DepartmentInfoVO {
        @Builder.Default
        private Segments segment = Segments.INDIVIDUAL;
        @Builder.Default
        private ScheduleVO schedule = ScheduleVO.builder().build();
        @Builder.Default
        private ContactDetailsVO contact = ContactDetailsVO.builder().build();
    }
}
