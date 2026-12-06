package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBaseServiceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabServiceType;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabServiceSelectorImplTest {

    private static final String RESPONSE = "{" + "\"active\":true" + "," + "\"serviceType\":\"APPLE_APP_STORE_SERVICE\""
            + "," + "\"type\":\"x\"" + "," + "\"__typename\":\"BaseService\"" + "}";

    private static List<Object> readWithArguments(final GitLabServiceSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.active());
        values.add(selector.serviceType());
        values.add(selector.type());
        values.add(selector.on(GitLabBaseServiceSelector.class, GitLabBaseServiceSelector::active));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabServiceSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabServiceSelectorImpl::new, GitLabServiceSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, GitLabServiceType.APPLE_APP_STORE_SERVICE, "x", true);
    }
}
