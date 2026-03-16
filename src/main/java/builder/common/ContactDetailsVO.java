package builder.common;

import helpers.directory.common.SocialNetwork;
import helpers.directory.loan.ApplicationType;
import helpers.directory.loan.CreditLine;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.util.List;

@Data
@Builder
@Accessors(fluent = true,chain = true)
@AllArgsConstructor
public class ContactDetailsVO {
    @Builder.Default
    private String position = "Должность";
    @Builder.Default
    private String phoneNumber = "2291230033";
    @Builder.Default
    private String mobileNumber = "2291230033";
    @Builder.Default
    private String faxNumber = "2291230033";
    @Builder.Default
    private String emailAddress = "test@softclub.by";
    @Builder.Default
    private SocialNetworksVO socialNetworks = SocialNetworksVO.builder().build();
    @Builder.Default
    private String addInfo = "Дополнительная информация о социальных сетях";

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class SocialNetworksVO {
        @Builder.Default
        private List<SocialNetwork> network = List.of(SocialNetwork.FACEBOOK);
        @Builder.Default
        private String url = "url";
        @Builder.Default
        private String addInfo = "Дополнительная информация по соц.сетям";
    }

}
