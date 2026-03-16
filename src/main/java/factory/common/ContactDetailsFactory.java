package factory.common;

import builder.common.ContactDetailsVO;
import builder.common.ContactDetailsVO.*;

import java.util.List;

public class ContactDetailsFactory {
    public final static ContactDetailsVO FULL = ContactDetailsVO.builder()
            .socialNetworks(SocialNetworksVO.builder().build())
            .build();

    public final static ContactDetailsVO ATM_FULL = ContactDetailsVO.builder()
            .position(null)
            .socialNetworks(null)
            .emailAddress(null)
            .faxNumber(null)
            .mobileNumber(null)
            .build();
}
