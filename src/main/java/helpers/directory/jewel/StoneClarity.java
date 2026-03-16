package helpers.directory.jewel;

import helpers.directory.Directory;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum StoneClarity implements Directory {
    FL("FL",1,"Абсолютно чистый камень. Нет ни включений ни внешних дефектов, которые можно было бы увидеть при 10 кратном увеличении (царапин, ямочек и т.д.)"),
    VVS1("VVS1",2,"Незначительные включения, которые очень, очень сложно увидеть при 10 кратном увеличении"),
    VVS2("VVS2",3,"Незначительные включения, которые очень сложно увидеть при 10 кратном увеличении"),
    VS1("VS1",4,"Незначительные включения, которые сложно увидеть при 10 кратном увеличении"),
    VS2("VS2",5,"Незначительные включения, которые можно (почти легко) увидеть при 10 кратном увеличении"),
    SI1("SI1",6,"Включения, которые легко увидеть при 10 кратном увеличении"),
    SI2("SI2",7,"Включения, которые очень легко увидеть при 10 кратном увеличении"),
    IF("IF",8,"Включений, видимых при 10 кратном увеличении нет. Возможны незначительные внешние дефекты (царапины, ямочки и т.д.)");

    private final String code;
    private final Integer number;
    private final String description;

}
