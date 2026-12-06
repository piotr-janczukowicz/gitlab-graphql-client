package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabIssuePermissionsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"adminIssue\":true" + "," + "\"adminIssueRelation\":true" + ","
            + "\"cloneIssue\":true" + "," + "\"createDesign\":true" + "," + "\"createNote\":true" + ","
            + "\"destroyDesign\":true" + "," + "\"moveDesign\":true" + "," + "\"moveIssue\":true" + ","
            + "\"readDesign\":true" + "," + "\"readIssue\":true" + "," + "\"reopenIssue\":true" + ","
            + "\"updateDesign\":true" + "," + "\"updateIssue\":true" + "}";

    private static List<Object> readWithArguments(final GitLabIssuePermissionsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.adminIssue());
        values.add(selector.adminIssueRelation());
        values.add(selector.cloneIssue());
        values.add(selector.createDesign());
        values.add(selector.createNote());
        values.add(selector.destroyDesign());
        values.add(selector.moveDesign());
        values.add(selector.moveIssue());
        values.add(selector.readDesign());
        values.add(selector.readIssue());
        values.add(selector.reopenIssue());
        values.add(selector.updateDesign());
        values.add(selector.updateIssue());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabIssuePermissionsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabIssuePermissionsSelectorImpl::new,
                GitLabIssuePermissionsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(true, true, true, true, true, true, true, true, true, true, true, true, true);
    }
}
