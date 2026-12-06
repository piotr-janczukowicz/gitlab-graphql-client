package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobTokenAccessibleProjectSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCiJobTokenAuthLogSelectorImplTest {

    private static final String RESPONSE = "{" + "\"lastAuthorizedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"originProject\":{\"avatarUrl\": \"x\"}" + "}";

    private static List<Object> readWithArguments(final GitLabCiJobTokenAuthLogSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.lastAuthorizedAt());
        values.add(selector.originProject(GitLabCiJobTokenAccessibleProjectSelector::avatarUrl));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCiJobTokenAuthLogSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCiJobTokenAuthLogSelectorImpl::new,
                GitLabCiJobTokenAuthLogSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(Instant.parse("2024-05-01T10:15:30Z"), "x");
    }
}
