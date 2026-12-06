package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSecurityPolicyValidationErrorSelectorImplTest {

    private static final String RESPONSE = "{" + "\"field\":\"x\"" + "," + "\"index\":1" + "," + "\"level\":\"x\"" + ","
            + "\"message\":\"x\"" + "," + "\"title\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabSecurityPolicyValidationErrorSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.field());
        values.add(selector.index());
        values.add(selector.level());
        values.add(selector.message());
        values.add(selector.title());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSecurityPolicyValidationErrorSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSecurityPolicyValidationErrorSelectorImpl::new,
                GitLabSecurityPolicyValidationErrorSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", 1, "x", "x", "x");
    }
}
