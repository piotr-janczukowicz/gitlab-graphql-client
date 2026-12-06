package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitIndexingAreaSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitIndexingProjectsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitIndexingState;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabOrbitIndexingSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"areas\":[{\"name\": \"x\"}]" + "," + "\"lastCompletedAt\":\"2024-05-01T10:15:30Z\"" + ","
                    + "\"projects\":{\"gaps\": 1}" + "," + "\"state\":\"NOT_STARTED\"" + "}";

    private static List<Object> readWithArguments(final GitLabOrbitIndexingSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.areas(GitLabOrbitIndexingAreaSelector::name));
        values.add(selector.lastCompletedAt());
        values.add(selector.projects(GitLabOrbitIndexingProjectsSelector::gaps));
        values.add(selector.state());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabOrbitIndexingSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabOrbitIndexingSelectorImpl::new, GitLabOrbitIndexingSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        List.of("x"), Instant.parse("2024-05-01T10:15:30Z"), 1, GitLabOrbitIndexingState.NOT_STARTED);
    }
}
