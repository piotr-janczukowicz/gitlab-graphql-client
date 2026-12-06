package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabTargetedMessageSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"id\":\"x\"" + "," + "\"roles\":[1]" + "," + "\"targetType\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabTargetedMessageSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.id());
        values.add(selector.roles());
        values.add(selector.targetType());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabTargetedMessageSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabTargetedMessageSelectorImpl::new,
                GitLabTargetedMessageSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", List.of(1), "x");
    }
}
