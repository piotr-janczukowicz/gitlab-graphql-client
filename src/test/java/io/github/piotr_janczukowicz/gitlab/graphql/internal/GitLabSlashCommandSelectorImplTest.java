package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSlashCommandSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"description\":\"x\"" + "," + "\"name\":\"x\"" + "," + "\"shouldSubmit\":true" + "}";

    private static List<Object> readWithArguments(final GitLabSlashCommandSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.description());
        values.add(selector.name());
        values.add(selector.shouldSubmit());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSlashCommandSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabSlashCommandSelectorImpl::new, GitLabSlashCommandSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", true);
    }
}
