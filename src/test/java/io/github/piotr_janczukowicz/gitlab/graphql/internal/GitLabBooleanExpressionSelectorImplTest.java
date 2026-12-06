package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabBooleanExpressionSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"field\":\"x\"" + "," + "\"operator\":\"x\"" + "," + "\"value\":true" + "}";

    private static List<Object> readWithArguments(final GitLabBooleanExpressionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.field());
        values.add(selector.operator());
        values.add(selector.value());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabBooleanExpressionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabBooleanExpressionSelectorImpl::new,
                GitLabBooleanExpressionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", true);
    }
}
