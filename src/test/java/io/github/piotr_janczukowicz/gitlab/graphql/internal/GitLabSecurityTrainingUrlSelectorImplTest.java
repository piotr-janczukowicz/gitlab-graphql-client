package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTrainingUrlRequestStatus;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSecurityTrainingUrlSelectorImplTest {

    private static final String RESPONSE = "{" + "\"identifier\":\"x\"" + "," + "\"name\":\"x\"" + ","
            + "\"status\":\"PENDING\"" + "," + "\"url\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabSecurityTrainingUrlSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.identifier());
        values.add(selector.name());
        values.add(selector.status());
        values.add(selector.url());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSecurityTrainingUrlSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSecurityTrainingUrlSelectorImpl::new,
                GitLabSecurityTrainingUrlSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", GitLabTrainingUrlRequestStatus.PENDING, "x");
    }
}
