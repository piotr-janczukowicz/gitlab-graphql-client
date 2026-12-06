package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabValueStreamStageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabValueStreamStagesFilterBuilder;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabValueStreamSelectorImplTest {

    private static final String RESPONSE = "{" + "\"id\":\"x\"" + "," + "\"name\":\"x\"" + ","
            + "\"namespace\":{\"achievementsPath\": \"x\"}" + "," + "\"project\":{\"actualRepositorySizeLimit\": 1.5}"
            + "," + "\"stages\":[{\"custom\": true}]" + "}";

    private static List<Object> readWithArguments(final GitLabValueStreamSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.id());
        values.add(selector.name());
        values.add(selector.namespace(GitLabNamespaceSelector::achievementsPath));
        values.add(selector.project(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.stages(
                GitLabValueStreamStagesFilterBuilder.builder().id("x").build(),
                GitLabValueStreamStageSelector::custom));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabValueStreamSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.stages(GitLabValueStreamStageSelector::custom));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabValueStreamSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabValueStreamSelectorImpl::new, GitLabValueStreamSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x", 1.5, List.of(true));
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabValueStreamSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabValueStreamSelectorImpl::new, GitLabValueStreamSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(List.of(true));
    }
}
