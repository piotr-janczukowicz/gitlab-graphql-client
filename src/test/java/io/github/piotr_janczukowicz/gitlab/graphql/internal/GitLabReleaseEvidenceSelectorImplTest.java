package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabReleaseEvidenceSelectorImplTest {

    private static final String RESPONSE = "{" + "\"collectedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"filepath\":\"x\""
            + "," + "\"id\":\"x\"" + "," + "\"sha\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabReleaseEvidenceSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.collectedAt());
        values.add(selector.filepath());
        values.add(selector.id());
        values.add(selector.sha());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabReleaseEvidenceSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabReleaseEvidenceSelectorImpl::new,
                GitLabReleaseEvidenceSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(Instant.parse("2024-05-01T10:15:30Z"), "x", "x", "x");
    }
}
