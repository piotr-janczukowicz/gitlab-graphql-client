package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.math.BigInteger;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabArtifactRegistryMavenVersionFileSelectorImplTest {

    private static final String RESPONSE = "{" + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"fileName\":\"x\""
            + "," + "\"id\":\"x\"" + "," + "\"md5\":\"x\"" + "," + "\"sha1\":\"x\"" + "," + "\"sha256\":\"x\"" + ","
            + "\"sha512\":\"x\"" + "," + "\"sizeBytes\":\"1\"" + "}";

    private static List<Object> readWithArguments(final GitLabArtifactRegistryMavenVersionFileSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.createdAt());
        values.add(selector.fileName());
        values.add(selector.id());
        values.add(selector.md5());
        values.add(selector.sha1());
        values.add(selector.sha256());
        values.add(selector.sha512());
        values.add(selector.sizeBytes());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabArtifactRegistryMavenVersionFileSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabArtifactRegistryMavenVersionFileSelectorImpl::new,
                GitLabArtifactRegistryMavenVersionFileSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(Instant.parse("2024-05-01T10:15:30Z"), "x", "x", "x", "x", "x", "x", BigInteger.ONE);
    }
}
