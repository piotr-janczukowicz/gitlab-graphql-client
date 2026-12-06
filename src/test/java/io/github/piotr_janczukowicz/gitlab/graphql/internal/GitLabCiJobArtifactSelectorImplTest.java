package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJobArtifactFileType;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.math.BigInteger;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCiJobArtifactSelectorImplTest {

    private static final String RESPONSE = "{" + "\"downloadPath\":\"x\"" + ","
            + "\"expireAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"expired\":true" + "," + "\"fileType\":\"ARCHIVE\""
            + "," + "\"id\":\"x\"" + "," + "\"name\":\"x\"" + "," + "\"size\":\"1\"" + "}";

    private static List<Object> readWithArguments(final GitLabCiJobArtifactSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.downloadPath());
        values.add(selector.expireAt());
        values.add(selector.expired());
        values.add(selector.fileType());
        values.add(selector.id());
        values.add(selector.name());
        values.add(selector.size());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCiJobArtifactSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabCiJobArtifactSelectorImpl::new, GitLabCiJobArtifactSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"),
                        true,
                        GitLabJobArtifactFileType.ARCHIVE,
                        "x",
                        "x",
                        BigInteger.ONE);
    }
}
