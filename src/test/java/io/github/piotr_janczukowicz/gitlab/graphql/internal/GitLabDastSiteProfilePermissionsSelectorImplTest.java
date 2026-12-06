package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDastSiteProfilePermissionsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"createOnDemandDastScan\":true" + "}";

    private static List<Object> readWithArguments(final GitLabDastSiteProfilePermissionsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.createOnDemandDastScan());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDastSiteProfilePermissionsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDastSiteProfilePermissionsSelectorImpl::new,
                GitLabDastSiteProfilePermissionsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true);
    }
}
