package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCiSubscriptionsProjectNamespaceDetailsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"id\":\"x\"" + "," + "\"name\":\"x\"" + "}";

    private static List<Object> readWithArguments(
            final GitLabCiSubscriptionsProjectNamespaceDetailsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.id());
        values.add(selector.name());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCiSubscriptionsProjectNamespaceDetailsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCiSubscriptionsProjectNamespaceDetailsSelectorImpl::new,
                GitLabCiSubscriptionsProjectNamespaceDetailsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x");
    }
}
