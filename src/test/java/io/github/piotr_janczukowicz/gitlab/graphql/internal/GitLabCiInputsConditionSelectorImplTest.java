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
class GitLabCiInputsConditionSelectorImplTest {

    private static final String RESPONSE = "{" + "\"children\":[{\"field\": \"x\"}]" + "," + "\"field\":\"x\"" + ","
            + "\"operator\":\"x\"" + "," + "\"value\":\"text\"" + "}";

    private static List<Object> readWithArguments(final GitLabCiInputsConditionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.children(GitLabCiInputsConditionSelector::field));
        values.add(selector.field());
        values.add(selector.operator());
        values.add(selector.value());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCiInputsConditionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCiInputsConditionSelectorImpl::new,
                GitLabCiInputsConditionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of("x"), "x", "x", GitLabCiInputsValue.of("text"));
    }
}
