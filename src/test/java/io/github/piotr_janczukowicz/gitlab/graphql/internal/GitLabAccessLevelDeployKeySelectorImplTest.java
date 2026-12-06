package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessLevelUserSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAccessLevelDeployKeySelectorImplTest {

    private static final String RESPONSE = "{" + "\"expiresAt\":\"2024-05-01\"" + "," + "\"id\":\"x\"" + ","
            + "\"title\":\"x\"" + "," + "\"user\":{\"avatarUrl\": \"x\"}" + "}";

    private static List<Object> readWithArguments(final GitLabAccessLevelDeployKeySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.expiresAt());
        values.add(selector.id());
        values.add(selector.title());
        values.add(selector.user(GitLabAccessLevelUserSelector::avatarUrl));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAccessLevelDeployKeySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAccessLevelDeployKeySelectorImpl::new,
                GitLabAccessLevelDeployKeySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(LocalDate.of(2024, 5, 1), "x", "x", "x");
    }
}
