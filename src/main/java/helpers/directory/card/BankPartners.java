package helpers.directory.card;

import helpers.directory.Directory;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum BankPartners implements Directory {
    BMRC("NBRBBY2X",1,"ОАО 'БМРЦ'"),
    VTB("SLANBY22",2,"ЗАО Банк ВТБ (Беларусь)"),
    RRB("REDJBY22",3,"ЗАО 'РРБ-Банк'"),
    MTB("MTBKBY22",6,"ЗАО 'МТБанк'"),
    BSB("UNBSBY2X",7,"ЗАО 'БСБ Банк'"),
    TECHNO("TECNBY22",8,"ОАО 'Технобанк'");

    private final String code;
    private final Integer number;
    private final String description;
}
