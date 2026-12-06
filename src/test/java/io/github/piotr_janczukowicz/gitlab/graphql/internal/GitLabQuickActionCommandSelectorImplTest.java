package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabQuickActionCommandSelectorImplTest {

    private static final String RESPONSE = "{" + "\"aliases\":[\"x\"]" + "," + "\"description\":\"x\"" + ","
            + "\"icon\":\"x\"" + "," + "\"name\":\"x\"" + "," + "\"params\":[\"x\"]" + "," + "\"warning\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabQuickActionCommandSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.aliases());
        values.add(selector.description());
        values.add(selector.icon());
        values.add(selector.name());
        values.add(selector.params());
        values.add(selector.warning());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabQuickActionCommandSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabQuickActionCommandSelectorImpl::new,
                GitLabQuickActionCommandSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of("x"), "x", "x", "x", List.of("x"), "x");
    }
}
