package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabIntegrationExclusionSelectorImplTest {

    private static final String RESPONSE = "{" + "\"group\":{\"achievementsPath\": \"x\"}" + ","
            + "\"project\":{\"actualRepositorySizeLimit\": 1.5}" + "}";

    private static List<Object> readWithArguments(final GitLabIntegrationExclusionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.group(GitLabGroupSelector::achievementsPath));
        values.add(selector.project(GitLabProjectSelector::actualRepositorySizeLimit));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabIntegrationExclusionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabIntegrationExclusionSelectorImpl::new,
                GitLabIntegrationExclusionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", 1.5);
    }
}
