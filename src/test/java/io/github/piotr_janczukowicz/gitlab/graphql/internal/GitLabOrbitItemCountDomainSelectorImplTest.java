package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitItemCountEntitySelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabOrbitItemCountDomainSelectorImplTest {

    private static final String RESPONSE = "{" + "\"entities\":[{\"count\": \"1\"}]" + "," + "\"name\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabOrbitItemCountDomainSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.entities(GitLabOrbitItemCountEntitySelector::count));
        values.add(selector.name());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabOrbitItemCountDomainSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabOrbitItemCountDomainSelectorImpl::new,
                GitLabOrbitItemCountDomainSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of(BigInteger.ONE), "x");
    }
}
