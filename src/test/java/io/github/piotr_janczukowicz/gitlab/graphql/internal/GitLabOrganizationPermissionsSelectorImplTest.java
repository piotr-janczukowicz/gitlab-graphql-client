package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabOrganizationPermissionsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"readCiCdAnalytics\":true" + "," + "\"readCycleAnalytics\":true"
            + "," + "\"readDora4Analytics\":true" + "," + "\"readOrganization\":true" + ","
            + "\"readProAiAnalytics\":true" + "," + "\"startArtifactCentralTrial\":true" + "}";

    private static List<Object> readWithArguments(final GitLabOrganizationPermissionsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.readCiCdAnalytics());
        values.add(selector.readCycleAnalytics());
        values.add(selector.readDora4Analytics());
        values.add(selector.readOrganization());
        values.add(selector.readProAiAnalytics());
        values.add(selector.startArtifactCentralTrial());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabOrganizationPermissionsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabOrganizationPermissionsSelectorImpl::new,
                GitLabOrganizationPermissionsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, true, true, true, true, true);
    }
}
