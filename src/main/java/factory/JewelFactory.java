package factory;

import builder.JewelVO;
import builder.JewelVO.*;
import builder.JewelVO.CoinVO.*;
import helpers.directory.jewel.JewelType;

public class JewelFactory {
    public static final JewelVO.ServiceJewelVO SERVICE_METAL_ACCOUNT = ServiceJewelVO.builder()
            .jewelType(JewelType.METAL_ACCOUNT)
            .build();

    public static final ServiceJewelVO SERVICE_METAL = ServiceJewelVO.builder()
            .jewelType(JewelType.METAL)
            .build();

    public static final ServiceJewelVO SERVICE_COIN = ServiceJewelVO.builder()
            .jewelType(JewelType.COIN)
            .build();

    public static final ServiceJewelVO SERVICE_STONE = ServiceJewelVO.builder()
            .jewelType(JewelType.STONE)
            .build();

    public static final StoneVO STONE = StoneVO.builder().build();

    public static final StoneVO ONLY_REQUIRED_STONE = StoneVO.builder()
            .photoImage(null)
            .certificate(null)
            .quality(null)
            .clarity(null)
            .color(null)
            .shape(null)
            .build();

    public static final CoinVO ONLY_REQUIRED_COIN = CoinVO.builder()
            .nominal(null)
            .coinStamping(null)
            .coinSeries(null)
            .coinSet(null)
            .photoImageObserve(null)
            .photoImageReverse(null)
            .havePack(null)
            .addInfo(null)
            .coinMaterial(null)
            .build();

    public static final MetalVO METAL = MetalVO.builder().build();

    public static final MetalAccountVO METAL_ACCOUNT = MetalAccountVO.builder().build();

    public static final CoinVO COIN = CoinVO.builder().build();

    public static final CoinMaterialVO COIN_MATERIAL = CoinMaterialVO.builder().build();

    public static final CoinVO COIN_WITH_MATERIAL = CoinVO.builder().coinMaterial(COIN_MATERIAL).build();

}
