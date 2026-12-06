package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDeploymentPermissionsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"approveDeployment\":true" + "," + "\"destroyDeployment\":true" + ","
            + "\"updateDeployment\":true" + "}";

    private static List<Object> readWithArguments(final GitLabDeploymentPermissionsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.approveDeployment());
        values.add(selector.destroyDeployment());
        values.add(selector.updateDeployment());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDeploymentPermissionsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDeploymentPermissionsSelectorImpl::new,
                GitLabDeploymentPermissionsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, true, true);
    }
}
