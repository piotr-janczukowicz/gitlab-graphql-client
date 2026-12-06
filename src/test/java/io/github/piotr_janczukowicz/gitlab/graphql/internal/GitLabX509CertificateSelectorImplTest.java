package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabX509IssuerSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabX509CertificateSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"certificateStatus\":\"x\"" + ","
            + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"email\":\"x\"" + "," + "\"id\":\"x\"" + ","
            + "\"serialNumber\":\"x\"" + "," + "\"subject\":\"x\"" + "," + "\"subjectKeyIdentifier\":\"x\"" + ","
            + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"x509Issuer\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + "}";

    private static List<Object> readWithArguments(final GitLabX509CertificateSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.certificateStatus());
        values.add(selector.createdAt());
        values.add(selector.email());
        values.add(selector.id());
        values.add(selector.serialNumber());
        values.add(selector.subject());
        values.add(selector.subjectKeyIdentifier());
        values.add(selector.updatedAt());
        values.add(selector.x509Issuer(GitLabX509IssuerSelector::createdAt));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabX509CertificateSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabX509CertificateSelectorImpl::new,
                GitLabX509CertificateSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z));
    }
}
