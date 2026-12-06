package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabMergeRequestPermissionsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"adminMergeRequest\":true" + "," + "\"canApprove\":true" + ","
            + "\"canMerge\":true" + "," + "\"cherryPickOnCurrentMergeRequest\":true" + "," + "\"createNote\":true" + ","
            + "\"pushToSourceBranch\":true" + "," + "\"readMergeRequest\":true" + "," + "\"removeSourceBranch\":true"
            + "," + "\"revertOnCurrentMergeRequest\":true" + "," + "\"updateMergeRequest\":true" + "}";

    private static List<Object> readWithArguments(final GitLabMergeRequestPermissionsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.adminMergeRequest());
        values.add(selector.canApprove());
        values.add(selector.canMerge());
        values.add(selector.cherryPickOnCurrentMergeRequest());
        values.add(selector.createNote());
        values.add(selector.pushToSourceBranch());
        values.add(selector.readMergeRequest());
        values.add(selector.removeSourceBranch());
        values.add(selector.revertOnCurrentMergeRequest());
        values.add(selector.updateMergeRequest());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabMergeRequestPermissionsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabMergeRequestPermissionsSelectorImpl::new,
                GitLabMergeRequestPermissionsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, true, true, true, true, true, true, true, true, true);
    }
}
