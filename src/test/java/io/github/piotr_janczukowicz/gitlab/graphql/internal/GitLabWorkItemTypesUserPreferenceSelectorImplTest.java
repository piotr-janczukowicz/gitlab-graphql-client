package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemTypeSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemTypesUserPreferenceSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"displaySettings\":\"text\"" + "," + "\"namespace\":{\"achievementsPath\": \"x\"}" + ","
                    + "\"sort\":\"CLOSED_AT_ASC\"" + "," + "\"workItemType\":{\"archived\": true}" + "}";

    private static List<Object> readWithArguments(final GitLabWorkItemTypesUserPreferenceSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.displaySettings());
        values.add(selector.namespace(GitLabNamespaceSelector::achievementsPath));
        values.add(selector.sort());
        values.add(selector.workItemType(GitLabWorkItemTypeSelector::archived));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabWorkItemTypesUserPreferenceSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabWorkItemTypesUserPreferenceSelectorImpl::new,
                GitLabWorkItemTypesUserPreferenceSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(GitLabJson.of("text"), "x", GitLabWorkItemSort.CLOSED_AT_ASC, true);
    }
}
