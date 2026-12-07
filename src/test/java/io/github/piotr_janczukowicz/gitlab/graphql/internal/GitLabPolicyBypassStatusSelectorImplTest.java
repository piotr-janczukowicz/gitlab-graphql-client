package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabPolicyBypassStatusSelectorImplTest {

    private static final String RESPONSE = "{" + "\"allowBypass\":true" + "," + "\"automaticallyBypassed\":true" + ","
            + "\"bypassed\":true" + "," + "\"id\":\"x\"" + "," + "\"name\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabPolicyBypassStatusSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.allowBypass());
        values.add(selector.automaticallyBypassed());
        values.add(selector.bypassed());
        values.add(selector.id());
        values.add(selector.name());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabPolicyBypassStatusSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabPolicyBypassStatusSelectorImpl::new,
                GitLabPolicyBypassStatusSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, true, true, "x", "x");
    }
}
