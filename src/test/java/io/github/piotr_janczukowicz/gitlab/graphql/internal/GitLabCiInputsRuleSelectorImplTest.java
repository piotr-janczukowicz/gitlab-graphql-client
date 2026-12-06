package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiInputsConditionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiInputsValue;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCiInputsRuleSelectorImplTest {

    private static final String RESPONSE = "{" + "\"conditionTree\":{\"field\": \"x\"}" + "," + "\"default\":\"text\""
            + "," + "\"if\":\"x\"" + "," + "\"options\":[\"text\"]" + "}";

    private static List<Object> readWithArguments(final GitLabCiInputsRuleSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.conditionTree(GitLabCiInputsConditionSelector::field));
        values.add(selector.defaultValue());
        values.add(selector.ifValue());
        values.add(selector.options());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCiInputsRuleSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabCiInputsRuleSelectorImpl::new, GitLabCiInputsRuleSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly("x", GitLabCiInputsValue.of("text"), "x", List.of(GitLabCiInputsValue.of("text")));
    }
}
