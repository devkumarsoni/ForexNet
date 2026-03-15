package com.forexnet.swiftmessageservice.service;

import com.forexnet.swiftmessageservice.entity.MessageType;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.format.DateTimeFormatter;
import java.util.Date;

@Service
public class SwiftMessageFormatter {

    private static final DateTimeFormatter SWIFT_DATE =
            DateTimeFormatter.ofPattern("yyMMdd");

    public String format(MessageType msg) {

        return String.format(
                "{1:F01%sXXXX0000000000}\n" +
                        "{2:I202%sXXXXN}\n" +
                        "{4:\n" +
                        ":20:%s\n" +
                        ":32A:%s%s%s\n" +
                        ":52A:%s\n" +
                        ":58A:%s\n" +
                        "-}",
                msg.getGroupId(),
                msg.getFromCurrency(),
                msg.getToCurrency(),
                msg.getNetDate(),
                msg.getToCurrency(),
                formatAmount(msg.getNetAmt()),
                msg.getTransactionType(),
                "TestBIC"
        );
    }

    private String formatAmount(BigDecimal amount) {
        return amount
                .setScale(2, RoundingMode.HALF_UP)
                .toPlainString()
                .replace('.', ',');
    }
}
