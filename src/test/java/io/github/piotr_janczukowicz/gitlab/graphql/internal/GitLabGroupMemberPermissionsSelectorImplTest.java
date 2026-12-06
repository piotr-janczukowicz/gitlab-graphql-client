package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupMemberPermissionsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"createCustomEmoji\":true" + "," + "\"createProjects\":true" + ","
            + "\"readGroup\":true" + "," + "\"removeGroup\":true" + "," + "\"viewEditPage\":true" + "}";

    private static List<Object> readWithArguments(final GitLabGroupMemberPermissionsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.createCustomEmoji());
        values.add(selector.createProjects());
        values.add(selector.readGroup());
        values.add(selector.removeGroup());
        values.add(selector.viewEditPage());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabGroupMemberPermissionsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabGroupMemberPermissionsSelectorImpl::new,
                GitLabGroupMemberPermissionsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, true, true, true, true);
    }
}
