package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabArtifactCentralCurrentUserAccessSelectorImplTest {

    private static final String RESPONSE = "{" + "\"canReadInheritedRoles\":true" + "," + "\"remainsAdmin\":true" + ","
            + "\"retainsAccess\":true" + "}";

    private static List<Object> readWithArguments(final GitLabArtifactCentralCurrentUserAccessSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.canReadInheritedRoles());
        values.add(selector.remainsAdmin());
        values.add(selector.retainsAccess());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabArtifactCentralCurrentUserAccessSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabArtifactCentralCurrentUserAccessSelectorImpl::new,
                GitLabArtifactCentralCurrentUserAccessSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, true, true);
    }
}
