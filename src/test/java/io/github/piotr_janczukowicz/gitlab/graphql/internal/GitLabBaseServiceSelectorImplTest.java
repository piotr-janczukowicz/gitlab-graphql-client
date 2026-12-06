package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabServiceType;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabBaseServiceSelectorImplTest {

    private static final String RESPONSE = "{" + "\"active\":true" + "," + "\"serviceType\":\"APPLE_APP_STORE_SERVICE\""
            + "," + "\"type\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabBaseServiceSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.active());
        values.add(selector.serviceType());
        values.add(selector.type());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabBaseServiceSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabBaseServiceSelectorImpl::new, GitLabBaseServiceSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, GitLabServiceType.APPLE_APP_STORE_SERVICE, "x");
    }
}
