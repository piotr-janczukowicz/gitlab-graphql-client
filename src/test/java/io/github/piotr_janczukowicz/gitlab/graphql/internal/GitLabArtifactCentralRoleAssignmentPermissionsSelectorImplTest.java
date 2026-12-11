package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabArtifactCentralRoleAssignmentPermissionsSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"leave\":true" + "," + "\"removeMember\":true" + "," + "\"updateRole\":true" + "}";

    private static List<Object> readWithArguments(
            final GitLabArtifactCentralRoleAssignmentPermissionsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.leave());
        values.add(selector.removeMember());
        values.add(selector.updateRole());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabArtifactCentralRoleAssignmentPermissionsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabArtifactCentralRoleAssignmentPermissionsSelectorImpl::new,
                GitLabArtifactCentralRoleAssignmentPermissionsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, true, true);
    }
}
