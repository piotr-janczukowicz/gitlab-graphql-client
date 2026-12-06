package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAscpSeverity;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAscpSecurityGuidelineSelectorImplTest {

    private static final String RESPONSE = "{" + "\"businessContext\":\"x\"" + "," + "\"id\":\"x\"" + ","
            + "\"legitimateUse\":\"x\"" + "," + "\"name\":\"x\"" + "," + "\"operation\":\"x\"" + ","
            + "\"securityBoundary\":\"x\"" + "," + "\"severityIfViolated\":\"LOW\"" + "}";

    private static List<Object> readWithArguments(final GitLabAscpSecurityGuidelineSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.businessContext());
        values.add(selector.id());
        values.add(selector.legitimateUse());
        values.add(selector.name());
        values.add(selector.operation());
        values.add(selector.securityBoundary());
        values.add(selector.severityIfViolated());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAscpSecurityGuidelineSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAscpSecurityGuidelineSelectorImpl::new,
                GitLabAscpSecurityGuidelineSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x", "x", "x", "x", GitLabAscpSeverity.LOW);
    }
}
