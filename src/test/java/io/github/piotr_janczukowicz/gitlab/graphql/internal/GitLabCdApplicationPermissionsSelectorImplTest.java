package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCdApplicationPermissionsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"createCdApplicationFlowDefinition\":true" + ","
            + "\"createCdApplicationLink\":true" + "," + "\"createCdRollout\":true" + "," + "\"createCdService\":true"
            + "," + "\"createCdVersionSet\":true" + "," + "\"readCdApplication\":true" + ","
            + "\"resolveCdRolloutGate\":true" + "," + "\"updateCdApplication\":true" + "," + "\"updateCdService\":true"
            + "}";

    private static List<Object> readWithArguments(final GitLabCdApplicationPermissionsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.createCdApplicationFlowDefinition());
        values.add(selector.createCdApplicationLink());
        values.add(selector.createCdRollout());
        values.add(selector.createCdService());
        values.add(selector.createCdVersionSet());
        values.add(selector.readCdApplication());
        values.add(selector.resolveCdRolloutGate());
        values.add(selector.updateCdApplication());
        values.add(selector.updateCdService());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCdApplicationPermissionsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCdApplicationPermissionsSelectorImpl::new,
                GitLabCdApplicationPermissionsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, true, true, true, true, true, true, true, true);
    }
}
