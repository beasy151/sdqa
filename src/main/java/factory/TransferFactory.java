package factory;

import builder.TransferVO;
import builder.TransferVO.*;
import builder.TransferVO.TransferTermVO.FeeTermTransferVO;
import builder.common.ScheduleVO;
import factory.common.ContactDetailsFactory;
import factory.common.ScheduleFactory;

public class TransferFactory {
    public final static FeeTermTransferVO FEE_TERM_TRANSFER_VO = FeeTermTransferVO.builder().build();

    public final static TransferTermVO ONLY_REQUIRED_TRANSFER_TERM = TransferTermVO.builder()
            .feeTermTransfer(null)
            .amountMin(null)
            .amountMax(null)
            .transferPeriod(null)
            .build();

    public final static TransferTermVO FULL_TERM = TransferTermVO.builder()
            .feeTermTransfer(FEE_TERM_TRANSFER_VO)
            .build();

    public final static ServiceTransferVO FULL_SERVICE = ServiceTransferVO.builder().build();

    public final static TransferVO FULL = TransferVO.builder()
            .serviceTransfer(TransferFactory.FULL_SERVICE)
            .transferTerm(TransferFactory.FULL_TERM)
            .schedule(ScheduleFactory.FULL)
            .contactDetail(ContactDetailsFactory.FULL)
            .build();

    public final static TransferVO ONLY_REQUIRED = TransferVO.builder()
            .serviceTransfer(ServiceTransferVO.builder()
                    .addInfo(null)
                    .canRecieve(null)
                    .url(null)
                    .service(null)
                    .build())
            .transferTerm(ONLY_REQUIRED_TRANSFER_TERM)
            .schedule(ScheduleVO.builder()
                    .standardMode(null)
                    .nonStandardMode(null)
                    .addInfo(null)
                    .build())
            .contactDetail(null)
            .build();

    public final static TransferVO ONLY_TERMS = TransferVO.builder()
            .serviceTransfer(TransferFactory.FULL_SERVICE)
            .transferTerm(TransferFactory.FULL_TERM)
            .schedule(null)
            .contactDetail(null)
            .build();
}
