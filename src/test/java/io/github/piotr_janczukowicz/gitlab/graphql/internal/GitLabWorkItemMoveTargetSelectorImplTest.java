package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemTypeSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemMoveTargetSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"sourceType\":{\"archived\": true}" + "," + "\"suggestedTargetType\":{\"archived\": true}" + ","
                    + "\"validTargetTypes\":[{\"archived\": true}]" + "}";

    private static List<Object> readWithArguments(final GitLabWorkItemMoveTargetSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.sourceType(GitLabWorkItemTypeSelector::archived));
        values.add(selector.suggestedTargetType(GitLabWorkItemTypeSelector::archived));
        values.add(selector.validTargetTypes(GitLabWorkItemTypeSelector::archived));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabWorkItemMoveTargetSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabWorkItemMoveTargetSelectorImpl::new,
                GitLabWorkItemMoveTargetSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, true, List.of(true));
    }
}
