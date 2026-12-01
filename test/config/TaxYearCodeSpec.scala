/*
 * Copyright 2026 HM Revenue & Customs
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package config

import base.SpecBase
import uk.gov.hmrc.time.TaxYear

class TaxYearCodeSpec extends SpecBase {


  "TaxYearCode" should {

    "create a code from a finish year using two-digit years" in {
      TaxYearCode(2026).toString mustBe "2526"
      TaxYearCode(2001).toString mustBe "0001"
    }

    "create a code from a TaxYear" in {
      val taxYear = TaxYear.current

      TaxYearCode(taxYear) mustBe TaxYearCode(taxYear.finishYear)
    }

    "create a code for the previous tax year" in {
      TaxYearCode.previousTaxYear mustBe TaxYearCode(TaxYear.current.previous)
    }

    "compare codes by their years and produce matching hash codes" in {
      val code = TaxYearCode(2026)

      code mustBe TaxYearCode(2026)
      code.hashCode mustBe TaxYearCode(2026).hashCode
      code.equals(TaxYearCode(2025)) mustBe false
      code.equals("2526") mustBe false
    }
  }
}
