package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabLocationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDependencyLocationSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"hasDependencyPaths\":true" + "," + "\"location\":{\"blobPath\": \"x\"}" + ","
                    + "\"occurrenceId\":\"x\"" + "," + "\"project\":{\"actualRepositorySizeLimit\": 1.5}" + "}";

    private static List<Object> readWithArguments(final GitLabDependencyLocationSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.hasDependencyPaths());
        values.add(selector.location(GitLabLocationSelector::blobPath));
        values.add(selector.occurrenceId());
        values.add(selector.project(GitLabProjectSelector::actualRepositorySizeLimit));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDependencyLocationSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDependencyLocationSelectorImpl::new,
                GitLabDependencyLocationSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, "x", "x", 1.5);
    }
}
