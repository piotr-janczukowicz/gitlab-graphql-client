package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBooleanExpressionSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabExpressionValueSelectorImplTest {

    private static final String RESPONSE = "{" + "\"field\":\"x\"" + "," + "\"__typename\":\"BooleanExpression\"" + "}";

    private static List<Object> readWithArguments(final GitLabExpressionValueSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.on(GitLabBooleanExpressionSelector.class, GitLabBooleanExpressionSelector::field));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabExpressionValueSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabExpressionValueSelectorImpl::new,
                GitLabExpressionValueSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x");
    }
}
